const preview = (text, max = 80) => (text.length > max ? text.slice(0, max) + "..." : text);

export default function NewsList({ news, onEdit, onDelete }) {
  if (news.length === 0) return <p>No news posts yet.</p>;

  return (
    <table>
      <thead>
        <tr>
          <th>Title</th>
          <th>Content</th>
          <th>Author</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        {news.map((n) => (
          <tr key={n.id}>
            <td>{n.title}</td>
            <td>{preview(n.content)}</td>
            <td>{n.author || "-"}</td>
            <td className="actions">
              <button onClick={() => onEdit(n)}>Edit</button>
              <button className="danger" onClick={() => onDelete(n.id)}>
                Delete
              </button>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}
