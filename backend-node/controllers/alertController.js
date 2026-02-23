
const asyncHandler = require('express-async-handler');
const Alert = require('../models/Alert');

// @desc    Get active alerts
// @route   GET /api/alerts
// @access  Private
const getAlerts = asyncHandler(async (req, res) => {
    // Get alerts that are not resolved, or get all? Typically active.
    // Let's get all sorted by active first.
    const alerts = await Alert.find({})
        .populate('patient', 'name')
        .sort({ status: 1, createdAt: -1 }); // 'Active' comes before 'Resolved' alphabetically? Active, Acknowledged, Resolved.

    // Better sort manually or enum index if needed, but simple sort works for now if we filter.
    // Let's just return all for the list and frontend can filter.
    res.json(alerts);
});

// @desc    Acknowledge alert
// @route   PUT /api/alerts/:id/acknowledge
// @access  Private
const acknowledgeAlert = asyncHandler(async (req, res) => {
    const alert = await Alert.findById(req.params.id);

    if (alert) {
        alert.status = 'Acknowledged';
        alert.acknowledgedBy = req.user._id;
        const updatedAlert = await alert.save();
        res.json(updatedAlert);
    } else {
        res.status(404);
        throw new Error('Alert not found');
    }
});

// @desc    Resolve alert
// @route   PUT /api/alerts/:id/resolve
// @access  Private
const resolveAlert = asyncHandler(async (req, res) => {
    const alert = await Alert.findById(req.params.id);

    if (alert) {
        alert.status = 'Resolved';
        alert.resolvedBy = req.user._id;
        const updatedAlert = await alert.save();
        res.json(updatedAlert);
    } else {
        res.status(404);
        throw new Error('Alert not found');
    }
});

module.exports = { getAlerts, acknowledgeAlert, resolveAlert };
