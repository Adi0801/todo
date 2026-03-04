-- Insert dummy Todo records
INSERT INTO todos (title, description, completed, created_at, updated_at) VALUES
('Complete Spring Boot Tutorial', 'Learn Spring Boot fundamentals and create a REST API', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Setup Database', 'Configure H2 database with Spring Boot application', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Write Unit Tests', 'Create unit tests for service layer', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Deploy to Production', 'Deploy the application to production server', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Fix Login Bug', 'Resolve authentication issue in login endpoint', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Update Documentation', 'Update API documentation with new endpoints', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Implement Caching', 'Add Redis caching for frequently accessed todos', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Code Review', 'Review pull requests from team members', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Performance Optimization', 'Optimize database queries for better performance', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Security Audit', 'Perform security audit and fix vulnerabilities', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
