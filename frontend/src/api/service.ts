const API_URL = import.meta.env.VITE_API_URL;

export async function fetchData(endpoint: string) {
  const response = await fetch(`${API_URL}/${endpoint}`);
  if (!response.ok) {
    throw new Error(`Fetch error: ${response.status}`);
  }
  return response.json();
}