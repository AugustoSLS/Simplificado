import { BrowserRouter, Routes, Route, Navigate } from 'react-router'

import Navigation from './components/Navigation'



// Rotas
import Settings from './pages/settings'



export default function App() {

  return (
    <section>
      <BrowserRouter>
      <Navigation/>
        <main>
          <Routes>
            <Route path="/" element={<Navigate to="/" />} />
            <Route path="/" element={<Navigate to="/" />} />
            <Route path="/" element={<Navigate to="/" />} />
            <Route path="/settings" element={<Settings />} />
          </Routes>
        </main>
      </BrowserRouter>
    </section>
  );
}