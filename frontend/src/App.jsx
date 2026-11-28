import { useEffect, useState } from "react";
import { getAllNews, createNews, updateNews, deleteNews } from "./api";
import NewsForm from "./NewsForm.jsx";
import NewsList from "./NewsList.jsx";

export default function App() {
  const [news, setNews] = useState([]);
  const [editing, setEditing] = useState(null); // the post being edited, or null
  const [error, setError] = useState("");

  const loadNews = async () => {
    try {
      setNews(await getAllNews());
      setError("");
    } catch (e) {
      setError("Could not load news. Is the backend running on port 8080?");
    }
  };

  useEffect(() => {
    loadNews();
  }, []);

  const handleSave = async (data) => {
    try {
      if (editing) {
        await updateNews(editing.id, data);
      } else {
        await createNews(data);
      }
      setEditing(null);
      await loadNews(); // refresh the list after every change
    } catch (e) {
      setError(e.message);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this post?")) return;
    try {
      await deleteNews(id);
      if (editing && editing.id === id) setEditing(null);
      await loadNews();
    } catch (e) {
      setError(e.message);
    }
  };

  return (
    <div className="container">
      <h1>News Management</h1>
      {error && <p className="error">{error}</p>}

      <NewsForm
        key={editing ? editing.id : "new"}
        editing={editing}
        onSave={handleSave}
        onCancel={() => setEditing(null)}
      />

      <NewsList news={news} onEdit={setEditing} onDelete={handleDelete} />
    </div>
  );
}
