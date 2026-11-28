import { useState } from "react";

export default function NewsForm({ editing, onSave, onCancel }) {
  const [title, setTitle] = useState(editing?.title ?? "");
  const [content, setContent] = useState(editing?.content ?? "");
  const [author, setAuthor] = useState(editing?.author ?? "");
  const [formError, setFormError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!title.trim() || !content.trim()) {
      setFormError("Title and content are required.");
      return;
    }
    setFormError("");
    await onSave({ title: title.trim(), content: content.trim(), author: author.trim() });
    if (!editing) {
      setTitle("");
      setContent("");
      setAuthor("");
    }
  };

  return (
    <form className="card" onSubmit={handleSubmit}>
      <h2>{editing ? `Edit post #${editing.id}` : "Create a post"}</h2>

      <label>
        Title *
        <input value={title} onChange={(e) => setTitle(e.target.value)} placeholder="Headline" />
      </label>

      <label>
        Content *
        <textarea
          rows="4"
          value={content}
          onChange={(e) => setContent(e.target.value)}
          placeholder="News description"
        />
      </label>

      <label>
        Author (optional)
        <input value={author} onChange={(e) => setAuthor(e.target.value)} placeholder="Author name" />
      </label>

      {formError && <p className="error">{formError}</p>}

      <div className="actions">
        <button type="submit">{editing ? "Save changes" : "Create"}</button>
        {editing && (
          <button type="button" className="secondary" onClick={onCancel}>
            Cancel
          </button>
        )}
      </div>
    </form>
  );
}
