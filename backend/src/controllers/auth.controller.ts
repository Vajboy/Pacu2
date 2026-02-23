import { Request, Response, NextFunction } from 'express';
import { PrismaClient } from '@prisma/client';
import { z } from 'zod';
import { hashPassword, comparePassword } from '../utils/hash';
import { generateToken } from '../utils/jwt';
import { successResponse, errorResponse } from '../utils/response';
import { config } from '../config/env';

const prisma = new PrismaClient();

// Zod Schemas
export const registerSchema = z.object({
    body: z.object({
        name: z.string().min(2),
        email: z.string().email(),
        password: z.string().min(6),
        role: z.enum(['NURSE', 'DOCTOR']),
        phone: z.string().optional(),
        adminSecret: z.string(),
    }),
});

export const loginSchema = z.object({
    body: z.object({
        email: z.string().email(),
        password: z.string(),
    }),
});

export const register = async (req: Request, res: Response, next: NextFunction) => {
    try {
        const { name, email, password, role, phone, adminSecret } = req.body;

        if (adminSecret !== config.ADMIN_SECRET) {
            return errorResponse(res, 'Invalid admin secret', 403);
        }

        const existingUser = await prisma.user.findUnique({ where: { email } });
        if (existingUser) {
            return errorResponse(res, 'Email already in use', 409);
        }

        const passwordHash = await hashPassword(password);
        const user = await prisma.user.create({
            data: {
                name,
                email,
                passwordHash,
                role,
                phone,
            },
        });

        const token = generateToken({ userId: user.id, role: user.role });

        return successResponse(res, {
            token,
            user: { id: user.id, name: user.name, email: user.email, role: user.role }
        }, 'User registered successfully', 201);
    } catch (error) {
        next(error);
    }
};

export const login = async (req: Request, res: Response, next: NextFunction) => {
    try {
        const { email, password } = req.body;

        const user = await prisma.user.findUnique({ where: { email } });
        if (!user) {
            return errorResponse(res, 'Invalid credentials', 401);
        }

        const isMatch = await comparePassword(password, user.passwordHash);
        if (!isMatch) {
            return errorResponse(res, 'Invalid credentials', 401);
        }

        const token = generateToken({ userId: user.id, role: user.role });

        return successResponse(res, {
            token,
            user: {
                id: user.id,
                name: user.name,
                email: user.email,
                role: user.role,
            },
        });
    } catch (error) {
        next(error);
    }
};

export const me = async (req: Request, res: Response, next: NextFunction) => {
    try {
        const userId = req.user!.id;
        const user = await prisma.user.findUnique({
            where: { id: userId },
            select: { id: true, name: true, email: true, role: true, phone: true, createdAt: true },
        });

        if (!user) {
            return errorResponse(res, 'User not found', 404);
        }

        return successResponse(res, { user });
    } catch (error) {
        next(error);
    }
};
