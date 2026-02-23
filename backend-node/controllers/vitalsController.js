const asyncHandler = require('express-async-handler');
const Vitals = require('../models/Vitals');
const Patient = require('../models/Patient');
const Alert = require('../models/Alert');

// @desc    Add new vitals
// @route   POST /api/vitals
// @access  Private (Nurse/Doctor)
const addVitals = asyncHandler(async (req, res) => {
    const { patientId, heartRate, bloodPressureSystolic, bloodPressureDiastolic, oxygenLevel, temperature } = req.body;

    const patient = await Patient.findById(patientId);

    if (!patient) {
        res.status(404);
        throw new Error('Patient not found');
    }

    const vitals = await Vitals.create({
        patient: patientId,
        nurse: req.user._id,
        heartRate,
        bloodPressureSystolic,
        bloodPressureDiastolic,
        oxygenLevel,
        temperature,
    });

    // Check for critical values and create alert
    let alertMessage = '';
    let isCritical = false;

    if (heartRate > 120 || heartRate < 50) {
        alertMessage += `Abnormal Heart Rate: ${heartRate}. `;
        isCritical = true;
    }
    if (oxygenLevel < 90) {
        alertMessage += `Low Oxygen Level: ${oxygenLevel}%. `;
        isCritical = true;
    }
    if (temperature > 39 || temperature < 35) {
        alertMessage += `Abnormal Temperature: ${temperature}. `;
        isCritical = true;
    }

    if (isCritical) {
        await Alert.create({
            patient: patientId,
            type: 'Critical Vitals',
            message: alertMessage,
            severity: 'High',
            status: 'Active',
        });
    }

    res.status(201).json(vitals);
});

// @desc    Get vitals by patient ID
// @route   GET /api/vitals/:patientId
// @access  Private
const getVitalsByPatient = asyncHandler(async (req, res) => {
    const vitals = await Vitals.find({ patient: req.params.patientId })
        .populate('nurse', 'name')
        .sort({ recordedAt: -1 });

    res.json(vitals);
});

module.exports = { addVitals, getVitalsByPatient };
