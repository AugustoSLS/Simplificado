import { BrowserRouter, Routes, Route, Navigate } from 'react-router'

import Navigation from './components/Navigation'



// Rotas
import Settings from './pages/settings'
import EnderecosForm from "./pages/forms/enderecosForm";
import DepartamentosForm from "./pages/forms/departamentosForm";
import FuncionariosForm from "./pages/forms/funcionariosForm";



export default function App() {

  return (
    <section>
      <BrowserRouter>
      <Navigation/>
        <main>
          <Routes>
            <Route path="/" element={<Navigate to="/" />} />
            <Route path="/settings" element={<Settings />} />
                <Route path="/enderecosForm" element={<EnderecosForm />} />
                <Route path="/departamentosForm" element={<DepartamentosForm />} />
                <Route path="/funcionariosForm" element={<FuncionariosForm />} />
          </Routes>
        </main>
      </BrowserRouter>
    </section>
  );
}