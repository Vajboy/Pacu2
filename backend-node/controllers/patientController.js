const asyncHandler = require('express-async-handler');
const Patient = require('../models/Patient');

// @desc    Create new patient
// @route   POST /api/patients
// @access  Private/Admin/Doctor/Nurse
const createPatient = asyncHandler(async (req, res) => {
    const { name, age, gender, contactNumber, diagnosis, assignedDoctor } = req.body;

    const patient = new Patient({
        name,
        age,
        gender,
        contactNumber,
        diagnosis,
        assignedDoctor,
        // status defaults to Admitted
    });

    const createdPatient = await patient.save();
    res.status(201).json(createdPatient);
});

// @desc    Get all patients
// @route   GET /api/patients
// @access  Private
const getPatients = asyncHandler(async (req, res) => {
    const patients = await Patient.find({}).populate('assignedDoctor', 'name email');
    res.json(patients);
});

// @desc    Get patient by ID
// @route   GET /api/patients/:id
// @access  Private
const getPatientById = asyncHandler(async (req, res) => {
    const patient = await Patient.findById(req.params.id).populate('assignedDoctor', 'name email');

    if (patient) {
        res.json(patient);
    } else {
        res.status(404);
        throw new Error('Patient not found');
    }
});

// @desc    Update patient
// @route   PUT /api/patients/:id
// @access  Private
const updatePatient = asyncHandler(async (req, res) => {
    const patient = await Patient.findById(req.params.id);

    if (patient) {
        patient.name = req.body.name || patient.name;
        patient.age = req.body.age || patient.age;
        patient.gender = req.body.gender || patient.gender;
        patient.contactNumber = req.body.contactNumber || patient.contactNumber;
        patient.diagnosis = req.body.diagnosis || patient.diagnosis;
        patient.assignedDoctor = req.body.assignedDoctor || patient.assignedDoctor;
        patient.status = req.body.status || patient.status;

        const updatedPatient = await patient.save();
        res.json(updatedPatient);
    } else {
        res.status(404);
        throw new Error('Patient not found');
    }
});

module.exports = {
    createPatient,
    getPatients,
    getPatientById,
    updatePatient,
};
