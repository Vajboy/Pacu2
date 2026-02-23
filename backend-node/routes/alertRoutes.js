const express = require('express');
const router = express.Router();
const { getAlerts, acknowledgeAlert, resolveAlert } = require('../controllers/alertController');
const { protect } = require('../middleware/authMiddleware');

router.route('/').get(protect, getAlerts);
router.route('/:id/acknowledge').put(protect, acknowledgeAlert);
router.route('/:id/resolve').put(protect, resolveAlert);

module.exports = router;
