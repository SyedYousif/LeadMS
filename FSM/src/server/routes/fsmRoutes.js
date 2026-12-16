const express = require("express");
const router = express.Router();

const {
    handleFSMEvent
} = require("../controllers/fsmController");

router.post("/event", handleFSMEvent);

module.exports = router;