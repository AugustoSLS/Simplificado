import { House, Settings, ChartLine, TextSearch } from 'lucide-react';
import { NavLink } from 'react-router';

import Theme from './theme';


export default function Navigation() {
    return (
        <nav>
            <ul>
                <li>
                    <NavLink to="/">
                        <House/>
                    </NavLink>
                </li>

                <li>
                    <NavLink to="/s">
                        <TextSearch/>
                    </NavLink>
                </li>

                <li>
                    <NavLink to="/d">
                        <ChartLine/>
                    </NavLink>
                </li>

                <li>
                    <NavLink to="/settings">
                        <Settings />
                    </NavLink>
                </li>
            </ul>
            <div className='navigation-theme'>
                <Theme />
            </div>
        </nav>
    );
}