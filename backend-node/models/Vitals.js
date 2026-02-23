const mongoose = require('mongoose');

const vitalsSchema = mongoose.Schema({
    patient: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'Patient',
        required: true,
    },
    nurse: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'User',
        required: true
    },
    heartRate: {
        type: Number,
        required: true,
    },
    bloodPressureSystolic: {
        type: Number,
        required: true,
    },
    bloodPressureDiastolic: {
        type: Number,
        required: true,
    },
    oxygenLevel: {
        type: Number,
        required: true,
    },
    temperature: {
        type: Number,
        required: true,
    },
    recordedAt: {
        type: Date,
        default: Date.now,
    }
}, {
    timestamps: true,
});

const Vitals = mongoose.model('Vitals', vitalsSchema);
module.exports = Vitals;
