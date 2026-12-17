import { useState, useEffect } from "react";
import ExpenseForm from "./components/ExpenseForm";
import ExpenseList from "./components/ExpenseList";
import "./App.css";

const API = "/api/expenses";
export const CATEGORIES = ["Food", "Transport", "Shopping", "Bills", "Fun", "Other"];

export default function App() {
  // STATE: expenses now come from the Java server, not localStorage.
  const [expenses, setExpenses] = useState([]);
  const [filter, setFilter] = useState("All");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  // EFFECT: runs once when the page opens and loads data from the API (SQL SELECT).
  useEffect(() => {
    fetch(API)
      .then((res) => {
        if (!res.ok) throw new Error("Server error");
        return res.json();
      })
      .then((data) => setExpenses(data))
      .catch(() => setError("Could not reach the server. Is the Java backend running?"))
      .finally(() => setLoading(false));
  }, []);

  // Add: send the expense to the server (SQL INSERT). The server returns the saved
  // row, including its new id. Returns true/false so the form knows if it worked.
  async function addExpense(expense) {
    try {
      const res = await fetch(API, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(expense),
      });
      if (!res.ok) throw new Error();
      const saved = await res.json();
      setExpenses([saved, ...expenses]);
      setError("");
      return true;
    } catch {
      setError("Could not save the expense. Check that the server is running.");
      return false;
    }
  }

  // Delete: ask the server to remove it (SQL DELETE), then update the screen.
  async function deleteExpense(id) {
    try {
      const res = await fetch(`${API}/${id}`, { method: "DELETE" });
      if (!res.ok) throw new Error();
      setExpenses(expenses.filter((e) => e.id !== id));
      setError("");
    } catch {
      setError("Could not delete the expense.");
    }
  }

  // DERIVED DATA: calculated from state, so it is not stored separately.
  const visible = filter === "All" ? expenses : expenses.filter((e) => e.category === filter);
  const total = visible.reduce((sum, e) => sum + e.amount, 0);

  return (
    <main className="app">
      <header className="top">
        <h1>Expense Tracker</h1>
        <p className="total-label">{filter === "All" ? "Total spent" : `Total spent on ${filter}`}</p>
        <p className="total">₹{total.toLocaleString("en-IN")}</p>
      </header>

      {error && <p className="banner" role="alert">{error}</p>}

      <ExpenseForm onAdd={addExpense} />

      <div className="filters" role="group" aria-label="Filter by category">
        {["All", ...CATEGORIES].map((c) => (
          <button
            key={c}
            className={c === filter ? "chip active" : "chip"}
            onClick={() => setFilter(c)}
          >
            {c}
          </button>
        ))}
      </div>

      {loading ? <p className="empty">Loading expenses...</p> : <ExpenseList expenses={visible} onDelete={deleteExpense} />}
    </main>
  );
}
