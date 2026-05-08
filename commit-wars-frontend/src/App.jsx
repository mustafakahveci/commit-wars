import { useEffect, useState } from "react";
import "./App.css";

const API_BASE_URL = "http://localhost:8080";

function App() {
  const [leaderboard, setLeaderboard] = useState([]);
  const [type, setType] = useState("weekly");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [username, setUsername] = useState("");
  const [githubUsername, setGithubUsername] = useState("");
  const [successMessage, setSuccessMessage] = useState("");

  const fetchLeaderboard = async (selectedType) => {
    try {
      setLoading(true);
      setError("");

      const response = await fetch(`${API_BASE_URL}/leaderboard/${selectedType}`);

      if (!response.ok) {
        throw new Error("Leaderboard could not be loaded.");
      }

      const data = await response.json();
      setLeaderboard(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const addUser = async (event) => {
  event.preventDefault();

  try {
    setError("");
    setSuccessMessage("");

    const response = await fetch(`${API_BASE_URL}/users`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        username,
        githubUsername,
      }),
    });

    if (!response.ok) {
      throw new Error("User could not be added.");
    }

    setUsername("");
    setGithubUsername("");
    setSuccessMessage("User added successfully.");

    fetchLeaderboard(type);
  } catch (err) {
    setError(err.message);
  }
};

  useEffect(() => {
    fetchLeaderboard(type);
  }, [type]);

  return (
    <main className="app">
      <section className="card">
        <h1>Commit Wars</h1>
        <p className="subtitle">
          GitHub push activity leaderboard for developers.
        </p>

        <form className="user-form" onSubmit={addUser}>
          <input
            type="text"
            placeholder="Developer name"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />

          <input
            type="text"
            placeholder="GitHub username"
            value={githubUsername}
            onChange={(e) => setGithubUsername(e.target.value)}
            required
          />

          <button type="submit">Add User</button>
        </form>

{successMessage && <p className="success">{successMessage}</p>}

        <div className="tabs">
          <button
            className={type === "weekly" ? "active" : ""}
            onClick={() => setType("weekly")}
          >
            Weekly
          </button>

          <button
            className={type === "monthly" ? "active" : ""}
            onClick={() => setType("monthly")}
          >
            Monthly
          </button>
        </div>

        {loading && <p>Loading leaderboard...</p>}

        {error && <p className="error">{error}</p>}

        {!loading && !error && (
          <table>
            <thead>
              <tr>
                <th>Rank</th>
                <th>Developer</th>
                <th>GitHub</th>
                <th>Pushes</th>
              </tr>
            </thead>
            <tbody>
              {leaderboard.map((entry, index) => (
                <tr key={entry.userId}>
                  <td>#{index + 1}</td>
                  <td>{entry.username}</td>
                  <td>{entry.githubUsername}</td>
                  <td>{entry.pushCount}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
        
        {!loading && !error && leaderboard.length === 0 && (
          <p>No leaderboard data found.</p>
        )}
        <p className="sync-note">
          Leaderboards are updated every 6 hours based on public GitHub activity data.
           Newly added users may appear after the next scheduled sync.
        </p>
      </section>
    </main>
  );
}

export default App;