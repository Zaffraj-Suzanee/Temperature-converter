const express = require("express");
const path = require("path");

const app = express();

const PORT = 3000;
const SPRING_URL = "http://springboot:8080";

app.use(express.json());

// Serve frontend
app.get("/", (req, res) => {
    res.sendFile(path.join(__dirname, "index.html"));
});

// ----------------------
// Convert Temperature
// ----------------------
app.post("/api/convert", async (req, res) => {

    const { value, unit } = req.body;

    try {

        const response = await fetch(
            `${SPRING_URL}/api/temperatures/convert?value=${value}&unit=${unit}`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "X-API-KEY": "EXPIRED-HACKER-KEY-999"
                }
            }
        );

        const data = await response.json();

        res.json(data);

    } catch (err) {

        console.log(err);

        res.status(500).json({
            error: "Failed to connect to Spring Boot"
        });

    }

});

// ----------------------
// Safety Check
// ----------------------
app.get("/api/safety", async (req, res) => {

    const { value, unit } = req.query;

    try {

        const response = await fetch(
            `${SPRING_URL}/api/temperatures/safety-check?value=${value}&unit=${unit}`
        );

        const data = await response.text();

        res.send(data);

    } catch (err) {

        res.status(500).send("Error");

    }

});

// ----------------------
// History
// ----------------------
app.get("/api/history", async (req, res) => {

    try {

        const response = await fetch(
            `${SPRING_URL}/api/temperatures/history`
        );

        const data = await response.json();

        res.json(data);

    } catch (err) {

        res.status(500).json({
            error: "Cannot load history"
        });

    }

});

// ----------------------
// Filter History
// ----------------------
app.get("/api/filter", async (req, res) => {

    const unit = req.query.unit;

    try {

        const response = await fetch(
            `${SPRING_URL}/api/temperatures/history/filter?unit=${unit}`
        );

        const data = await response.json();

        res.json(data);

    } catch (err) {

        res.status(500).json({
            error: "Cannot filter history"
        });

    }

});

app.listen(PORT, () => {

    console.log(`Server running at http://localhost:${PORT}`);

});