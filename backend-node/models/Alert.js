const mongoose = require('mongoose');

const alertSchema = mongoose.Schema({
    patient: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'Patient',
        required: true,
    },
    type: {
        type: String, // e.g., "Critical Vitals", "Patient Distress"
        required: true,
    },
    message: {
        type: String,
        required: true,
    },
    severity: {
        type: String,
        enum: ['Low', 'Medium', 'High', 'Critical'],
        required: true,
    },
    status: {
        type: String,
        enum: ['Active', 'Acknowledged', 'Resolved'],
        default: 'Active',
    },
    acknowledgedBy: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'User',
    },
    resolvedBy: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'User',
    }
}, {
    timestamps: true,
});

const Alert = mongoose.model('Alert', alertSchema);
module.exports = Alert;
