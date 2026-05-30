import { Container, Row, Col, Card } from 'react-bootstrap';
import { FaUsers, FaBed, FaExclamationCircle } from 'react-icons/fa';

const AdminDashboard = () => {
    return (
        <Container fluid>
            <h2 className="mb-4">Admin Dashboard</h2>
            <Row>
                <Col md={4} className="mb-4">
                    <Card className="shadow-sm border-0 bg-primary text-white">
                        <Card.Body className="d-flex align-items-center justify-content-between p-4">
                            <div>
                                <h6 className="text-uppercase mb-1">Total Students</h6>
                                <h2 className="mb-0">120</h2>
                            </div>
                            <FaUsers size={40} opacity={0.5} />
                        </Card.Body>
                    </Card>
                </Col>
                <Col md={4} className="mb-4">
                    <Card className="shadow-sm border-0 bg-success text-white">
                        <Card.Body className="d-flex align-items-center justify-content-between p-4">
                            <div>
                                <h6 className="text-uppercase mb-1">Available Rooms</h6>
                                <h2 className="mb-0">15</h2>
                            </div>
                            <FaBed size={40} opacity={0.5} />
                        </Card.Body>
                    </Card>
                </Col>
                <Col md={4} className="mb-4">
                    <Card className="shadow-sm border-0 bg-danger text-white">
                        <Card.Body className="d-flex align-items-center justify-content-between p-4">
                            <div>
                                <h6 className="text-uppercase mb-1">Pending Complaints</h6>
                                <h2 className="mb-0">4</h2>
                            </div>
                            <FaExclamationCircle size={40} opacity={0.5} />
                        </Card.Body>
                    </Card>
                </Col>
            </Row>
        </Container>
    );
};

export default AdminDashboard;
