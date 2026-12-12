import axios from 'axios';
export const api=axios.create({baseURL:import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api'});
export function readSession(){try{return JSON.parse(localStorage.getItem('expensehub.session'))}catch{return null}}
api.interceptors.request.use(config=>{const session=readSession();if(session?.token && !config.url.startsWith('/auth/'))config.headers.Authorization=`Bearer ${session.token}`;return config});
api.interceptors.response.use(r=>r,e=>{if(e.response?.status===401 && !e.config?.url?.startsWith('/auth/')){localStorage.removeItem('expensehub.session');window.dispatchEvent(new Event('expensehub:logout'))}return Promise.reject(e)});
export function errorMessage(e){const data=e.response?.data;return Object.values(data?.errors || {}).join('. ') || data?.message || (e.response?'Request failed. Please try again.':'Cannot reach backend. Check that Spring Boot is running.');}
