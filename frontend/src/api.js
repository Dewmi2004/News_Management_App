const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080/api/news";

async function request(url, options) {
  const res = await fetch(url, options);
  if (!res.ok) {
    let message = `Request failed (${res.status})`;
    try {
      const body = await res.json();
      message = Object.values(body).join(", ") || message;
    } catch {
      /* response had no JSON body */
    }
    throw new Error(message);
  }
  return res.status === 204 ? null : res.json();
}

const json = (method, body) => ({
  method,
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify(body),
});

export const getAllNews = () => request(BASE_URL);
export const createNews = (news) => request(BASE_URL, json("POST", news));
export const updateNews = (id, news) => request(`${BASE_URL}/${id}`, json("PUT", news));
export const deleteNews = (id) => request(`${BASE_URL}/${id}`, { method: "DELETE" });
