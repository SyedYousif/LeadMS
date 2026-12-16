exports.handleFSMEvent = (req, res) => {

    const { machine, event, payload } = req.body;

    // Select the appropriate machine,
    // process the event and return its result.

    res.json({
        success: true,
        machine,
        event,
        message: "FSM event received"
    });
};