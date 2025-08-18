const API_URL = import.meta.env.VITE_API_URL;

export async function fetchData(endpoint: string) {
  const response = await fetch(`${API_URL}/${endpoint}`);
  if (!response.ok) {
    throw new Error(`Fetch error: ${response.status}`);
  }
  return response.json();
}

export async function postData(endpoint: string, data: FormData) {
  const response = await fetch(`${API_URL}/${endpoint}`, {
    method: "POST",
    body: data,
  });
  if (!response.ok) {
    throw new Error(`Fetch error: ${response.status}`);
  }
  if (response.headers.get("Content-Type")?.includes("application/json")) {
    return response.json();
  }

  // Otherwise, just return null
  return null;
}