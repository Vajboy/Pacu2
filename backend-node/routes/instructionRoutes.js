const express = require('express');
const router = express.Router();
const {
    createInstruction,
    getInstructionsByPatient,
    updateInstructionStatus,
} = require('../controllers/instructionController');
const { protect } = require('../middleware/authMiddleware');
// const { authorize } = require('../middleware/roleMiddleware'); // Can add Role middleware if needed

router.route('/').post(protect, createInstruction);
router.route('/:patientId').get(protect, getInstructionsByPatient);
router.route('/:id/status').put(protect, updateInstructionStatus);

module.exports = router;
