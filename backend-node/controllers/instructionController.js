const asyncHandler = require('express-async-handler');
const Instruction = require('../models/Instruction');

// @desc    Create instruction
// @route   POST /api/instructions
// @access  Private (Doctor)
const createInstruction = asyncHandler(async (req, res) => {
    const { patientId, title, description, priority } = req.body;

    const instruction = await Instruction.create({
        doctor: req.user._id,
        patient: patientId,
        title,
        description,
        priority,
    });

    res.status(201).json(instruction);
});

// @desc    Get instructions by patient ID
// @route   GET /api/instructions/:patientId
// @access  Private
const getInstructionsByPatient = asyncHandler(async (req, res) => {
    const instructions = await Instruction.find({ patient: req.params.patientId })
        .populate('doctor', 'name')
        .sort({ createdAt: -1 });

    res.json(instructions);
});

// @desc    Update instruction status
// @route   PUT /api/instructions/:id/status
// @access  Private
const updateInstructionStatus = asyncHandler(async (req, res) => {
    const { status } = req.body;
    const instruction = await Instruction.findById(req.params.id);

    if (instruction) {
        instruction.status = status;
        const updatedInstruction = await instruction.save();
        res.json(updatedInstruction);
    } else {
        res.status(404);
        throw new Error('Instruction not found');
    }
});

module.exports = { createInstruction, getInstructionsByPatient, updateInstructionStatus };
