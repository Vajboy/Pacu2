import { Router } from 'express';
import authRoutes from './auth.routes';
import patientRoutes from './patients.routes';
import episodeRoutes from './episodes.routes';
import vitalsRoutes from './vitals.routes';
import { episodeMessagesRouter, taskRouter } from './messages.routes';

const router = Router();

// Mount routes
router.use('/auth', authRoutes);
router.use('/patients', patientRoutes);
router.use('/episodes', episodeRoutes); // /api/episodes

// Nested routes (using mergeParams in the sub-routers)
// /api/episodes/:episodeId/vitals
router.use('/episodes/:episodeId/vitals', vitalsRoutes);

// /api/episodes/:episodeId/messages
router.use('/episodes/:episodeId/messages', episodeMessagesRouter);

// /api/messages (for task updates)
router.use('/messages', taskRouter);

// Global Alerts
import { getAllAlerts } from '../controllers/vitals.controller';
import { authenticate } from '../middleware/auth';
router.get('/alerts', authenticate, getAllAlerts);

export default router;
