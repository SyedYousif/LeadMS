require("dotenv").config();
const express = require("express");
const cors = require("cors");

const fsmRoutes = require("./routes/fsmRoutes");

const app = express();

app.use(cors());
app.use(express.json());

app.use("/fsm", fsmRoutes);

app.get("/", (req, res) => {
    res.json({
        message: "LeadMS FSM Server Running"
    });
});

app.listen(3001, () => {
    console.log("FSM running on http://localhost:3001");
});