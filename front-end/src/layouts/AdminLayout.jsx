import { Outlet, useNavigate } from 'react-router-dom';
import { Container, Row, Col, Nav, Navbar, Button } from 'react-bootstrap';
import { logout } from '../services/authService';

const AdminLayout = () => {
    const navigate = useNavigate();

    const handleLogout = () => {
        logout();
        navigate('/login');
    };

    return (
        <div style={{ minHeight: '100vh', display: 'flex', flexDirection: 'column' }}>
            <Navbar bg="dark" variant="dark" expand="lg" className="mb-0">
                <Container fluid>
                    <Navbar.Brand href="#home">HMS Admin Panel</Navbar.Brand>
                    <Navbar.Toggle aria-controls="basic-navbar-nav" />
                    <Navbar.Collapse className="justify-content-end">
                        <Button variant="outline-light" onClick={handleLogout}>Logout</Button>
                    </Navbar.Collapse>
                </Container>
            </Navbar>
            <Container fluid className="flex-grow-1 d-flex p-0">
                <Row className="w-100 m-0">
                    <Col md={2} className="bg-dark text-white p-3" style={{ minHeight: 'calc(100vh - 56px)' }}>
                        <Nav className="flex-column">
                            <Nav.Link className="text-white" onClick={() => navigate('/admin/dashboard')}>Dashboard</Nav.Link>
                            <Nav.Link className="text-white" onClick={() => navigate('/admin/rooms')}>Manage Rooms</Nav.Link>
                            <Nav.Link className="text-white" onClick={() => navigate('/admin/students')}>Manage Students</Nav.Link>
                        </Nav>
                    </Col>
                    <Col md={10} className="p-4 bg-light">
                        <Outlet />
                    </Col>
                </Row>
            </Container>
        </div>
    );
};

export default AdminLayout;
