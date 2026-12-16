import axios from "axios";

const FSM_API = "http://localhost:3001/fsm";

export async function sendFSMEvent(
    machine,
    event,
    payload = {}
) {
    const response = await axios.post(
        `${FSM_API}/event`,
        {
            machine,
            event,
            payload
        }
    );

    return response.data;
}