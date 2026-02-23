const express = require('express');
const router = express.Router();
const { addVitals, getVitalsByPatient } = require('../controllers/vitalsController');
const { protect } = require('../middleware/authMiddleware');

router.route('/').post(protect, addVitals);
router.route('/:patientId').get(protect, getVitalsByPatient);

module.exports = router;
