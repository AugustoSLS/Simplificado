import { House, Settings, ChartLine, TextSearch } from 'lucide-react';
import { NavLink } from 'react-router';

import Theme from './theme';


export default function Navigation() {
    return (
        <nav>
            <ul>
                <li>
                    <NavLink to="/a" end>
                        <House/>
                    </NavLink>
                </li>

                <li>
                    <NavLink to="/b" end>
                        <TextSearch/>
                    </NavLink>
                </li>

                <li>
                    <NavLink to="/" end>
                        <ChartLine/>
                    </NavLink>
                </li>

                <li>
                    <NavLink to="/settings" end>
                        <Settings/>
                    </NavLink>
                </li>
            </ul>
            <div className='navigation-theme'>
                <Theme />
            </div>
        </nav>
    );
}