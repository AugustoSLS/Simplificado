import {useState, useEffect } from 'react';
import { Sun, Moon } from 'lucide-react';

import  '../styles/theme.css'

export default function Theme() {
    const [tema, setTema] = useState(localStorage.getItem('tema') || 'light');

    useEffect(() => {
        document.documentElement.setAttribute('data-theme', tema);
        localStorage.setItem('tema', tema);
    }, [tema]);

    return (
        <button
        type='button'
        className='themeButton'
        onClick={() => setTema(tema === 'light' ? 'dark' : 'light')}
        aria-label={tema === 'light' ? 'Ativar tema escuro' : 'Ativar tema claro'}>
            {tema === 'light' ? <Sun /> : <Moon />}
        </button>
    );
}