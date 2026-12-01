-- Datos iniciales importados desde database/LibreriaHuberDB.sql (compatibles con H2)

MERGE INTO categoria (id, created_at, updated_at, nombre, descripcion) KEY(id) VALUES
(1, '2026-10-09 09:31:40', '2026-10-09 09:31:40', 'Literatura', 'Novelas, relatos, cuentos y narrativa para todos los lectores.'),
(2, '2026-10-09 09:31:40', '2026-10-09 09:31:40', 'Tecnologia', 'Libros de innovacion, inteligencia artificial y cultura digital.'),
(3, '2026-10-09 09:31:40', '2026-10-09 09:31:40', 'Ciencia Ficcion', 'Relatos de futuros posibles, ciencia, espacio y aventuras.'),
(4, '2026-10-09 09:31:40', '2026-10-09 09:31:40', 'Negocios', 'Libros de gestion, emprendimiento y administracion.'),
(5, '2026-10-09 09:31:40', '2026-10-09 09:31:40', 'Infantil', 'Lecturas educativas y aventuras para ninas y ninos.');

MERGE INTO metodo_pago (id, activo, created_at, updated_at, nombre, descripcion, tipo_metodo) KEY(id) VALUES
(1, TRUE, '2026-10-09 09:31:40', '2026-10-09 09:31:40', 'Tarjeta de demostracion Huber', 'Metodo de prueba; no confirma ningun cobro real.', 'TARJETA');

MERGE INTO producto (id, id_categoria, precio, stock, created_at, updated_at, codigo, marca, nombre, descripcion, imagen_url) KEY(id) VALUES
(1, 1, 49.90, 12, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-001', 'Editorial Planeta', 'El faro de los recuerdos', 'Autor: Lucia Ramirez. Una historia de amistad y secretos en una ciudad costera.', 'https://covers.openlibrary.org/b/id/1946682-L.jpg'),
(2, 1, 38.50, 20, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-002', 'Editorial Alfaguara', 'Cartas bajo la lluvia', 'Autor: Valeria Torres. Una novela sobre segundas oportunidades y cartas que cambian una vida.', 'https://covers.openlibrary.org/b/id/4909999-L.jpg'),
(3, 1, 59.90, 9, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-003', 'Editorial Anagrama', 'La casa del silencio', 'Autor: Mateo Salazar. Un misterio familiar se revela tras el regreso al pueblo natal.', 'https://covers.openlibrary.org/b/id/7800119-L.jpg'),
(4, 1, 43.00, 16, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-004', 'Editorial Planeta', 'Rutas de papel', 'Autor: Camila Navarro. Relatos de viajes y encuentros que transforman a sus protagonistas.', 'https://covers.openlibrary.org/b/id/10506706-L.jpg'),
(5, 2, 74.90, 15, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-005', 'Editorial Debate', 'Inteligencia Artificial para Todos', 'Autor: Luis Moreno. Guia clara sobre como la inteligencia artificial transforma el trabajo y la vida diaria.', 'https://covers.openlibrary.org/b/id/12429107-L.jpg'),
(6, 2, 69.90, 18, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-006', 'Editorial Paidos', 'El Futuro de la Ciberseguridad', 'Autor: Daniel Castro. Claves practicas para proteger la privacidad y la informacion en la era conectada.', 'https://covers.openlibrary.org/b/id/14833982-L.jpg'),
(7, 2, 89.00, 10, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-007', 'Editorial Gustavo Gili', 'Diseno de Experiencias Digitales', 'Autor: Sofia Vega. Principios esenciales de diseno centrado en las personas y usabilidad moderna.', 'https://covers.openlibrary.org/b/id/10239283-L.jpg'),
(8, 2, 95.00, 8, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-008', 'Editorial Conecta', 'Innovacion y Transformacion Digital', 'Autor: Andres Munoz. Estrategias tecnologicas y cultura de innovacion para proyectos modernos.', 'https://covers.openlibrary.org/b/id/14785992-L.jpg'),
(9, 3, 58.00, 8, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-009', 'Editorial Minotauro', 'Mision Horizonte', 'Autor: Rocio Cardenas. Una tripulacion recibe una senal imposible desde una luna distante.', 'https://covers.openlibrary.org/b/id/14616014-L.jpg'),
(10, 3, 62.00, 12, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-010', 'Editorial Nova', 'El eco de Andromeda', 'Autor: Bruno Ortega. Una cientifica descubre una nueva forma de comunicacion espacial.', 'https://covers.openlibrary.org/b/id/11344400-L.jpg'),
(11, 3, 52.50, 13, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-011', 'Editorial Minotauro', 'Ciudad de Neon', 'Autor: Daniela Rivas. En una metropoli futura, una investigadora descubre un secreto oculto.', 'https://covers.openlibrary.org/b/id/13148668-L.jpg'),
(12, 3, 66.00, 7, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-012', 'Editorial Nova', 'Orbita infinita', 'Autor: Mateo Ruiz. La exploracion de un planeta abre preguntas sobre la humanidad.', 'https://covers.openlibrary.org/b/id/5540850-L.jpg'),
(13, 4, 55.90, 11, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-013', 'Editorial Deusto', 'Ideas que emprenden', 'Autor: Paula Rojas. Herramientas practicas para transformar ideas en negocios sostenibles.', 'https://covers.openlibrary.org/b/id/8231771-L.jpg'),
(14, 4, 81.00, 13, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-014', 'Editorial Gestion 2000', 'Liderazgo y Equipos de Alto Impacto', 'Autor: Ricardo Mendez. Metodos practicos de planificacion, organizacion y liderazgo moderno.', 'https://covers.openlibrary.org/b/id/10418284-L.jpg'),
(15, 4, 72.90, 14, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-015', 'Editorial Conecta', 'Ventas en la era digital', 'Autor: Nicole Herrera. Canales digitales, experiencia del cliente y gestion comercial.', 'https://covers.openlibrary.org/b/id/10168707-L.jpg'),
(16, 4, 76.00, 10, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-016', 'Editorial Deusto', 'Finanzas para emprendedores', 'Autor: Alberto Leon. Conceptos esenciales de costos, ingresos y flujo de caja.', 'https://covers.openlibrary.org/b/id/13620967-L.jpg'),
(17, 5, 34.90, 22, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-017', 'Editorial SM', 'Aventura en el bosque azul', 'Autor: Mariana Ponce. Dos amigos descubren la importancia de cuidar la naturaleza.', 'https://covers.openlibrary.org/b/id/8157718-L.jpg'),
(18, 5, 29.90, 25, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-018', 'Editorial Norma', 'El tren de las estrellas', 'Autor: Rosa Quiroz. Un viaje magico ensena el valor de compartir y colaborar.', 'https://covers.openlibrary.org/b/id/13241123-L.jpg'),
(19, 5, 39.50, 18, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-019', 'Editorial SM', 'Pequenos descubridores', 'Autor: Esteban Flores. Experimentos simples y preguntas para mentes curiosas.', 'https://covers.openlibrary.org/b/id/12043351-L.jpg'),
(20, 5, 31.00, 23, '2026-10-09 09:31:57', '2026-10-09 09:31:57', 'HUB-DEMO-020', 'Editorial Norma', 'La tortuga y el cometa', 'Autor: Natalia Campos. Un cuento ilustrado sobre paciencia, amistad y valentia.', 'https://covers.openlibrary.org/b/id/10527843-L.jpg'),
(32, 2, 64.90, 20, '2026-10-09 17:41:41', '2026-10-09 20:09:10', 'HUB-DEMO-021', 'Editorial Critica', 'Historia de la Computacion Moderna', 'Autor: Carlos Mendoza. Un recorrido fascinante desde las primeras maquinas hasta la era digital.', 'https://covers.openlibrary.org/b/id/14721473-L.jpg');

MERGE INTO usuarios (id, fecha_nacimiento, numero_documento, telefono, tipo_documento, apellidos, nombres, email, password, type) KEY(id) VALUES
(1, '1995-02-12', '73980121', '900220101', 'DNI', 'Huber', 'Administrador', 'admin@huber.example', '$2y$10$J7HvYn/sqPCiZ6QlZ2PNMu2fyE32/ZGTLXzo.3ulOHrLIecXu8rB2', 'ADMIN'),
(2, '2001-06-21', '73980122', '900220102', 'DNI', 'Paredes', 'Carlos', 'cliente1@huber.example', '$2y$10$wP1r3lLgfy79Z75/nstLke4lf01ewhOxopV9hgVHOs66bYYhsyaxW', 'CLIENTE'),
(3, '2000-11-09', '73980123', '900220103', 'DNI', 'Flores', 'Maria', 'cliente2@huber.example', '$2y$10$tGMcYc8CPw36VRqxa5tFUercnRqSNP7A9K0L9kchckGwz8qto/S9m', 'CLIENTE'),
(4, '2004-09-29', '70982384', '999666999', 'DNI', 'Arimateo', 'Lucho', 'lucho@gmail.com', '$2a$10$X9Bj498CtVxbg/rw6apsQOnYthf7ySleLcZ1P8q.RMXUFEXzO9BlW', 'CLIENTE'),
(5, '2005-02-02', '78223746', '999888222', 'DNI', 'Wazowski', 'Mike', 'mike@gmail.com', '$2a$10$b3/DV6gRW8hEyXN9yBmxfu7KMuy/.GPXs3cZyyZ3EaSmeHrQe/RM6', 'CLIENTE'),
(6, '2000-01-01', '78223747', '999888111', 'DNI', 'Administrador', 'Christian', 'christian@gmail.com', '$2y$10$W2IDdpNZC9raenMRiFygPO.ulGBrHbddpm.ZxCsJwWefiln4Tmrki', 'ADMIN'),
(7, '1995-01-01', '99999999', '999000111', 'DNI', 'Local', 'Admin', 'admin@libreriahuber.com', '$2a$10$.NmMvNzwDesJKpeI5OWr8eWA9avhdax6BKLMEmhcr13izhAO90cQW', 'ADMIN');

-- Pedidos de demostración para reportes de ventas
MERGE INTO pedido (id, id_metodo_pago, id_usuario, total, created_at, fecha, updated_at, estado) KEY(id) VALUES
(1, 1, 2, 124.80, '2026-11-05 10:15:00', '2026-11-05 10:15:00', '2026-11-05 10:15:00', 'entregado'),
(2, 1, 3, 152.90, '2026-11-12 14:40:00', '2026-11-12 14:40:00', '2026-11-12 14:40:00', 'entregado'),
(3, 1, 4, 118.00, '2026-11-18 17:20:00', '2026-11-18 17:20:00', '2026-11-18 17:20:00', 'enviado'),
(4, 1, 5, 165.90, '2026-11-22 11:05:00', '2026-11-22 11:05:00', '2026-11-22 11:05:00', 'procesado'),
(5, 1, 2, 94.80,  '2026-11-25 16:30:00', '2026-11-25 16:30:00', '2026-11-25 16:30:00', 'procesado');

MERGE INTO detalle_pedido (id, id_pedido, id_producto, cantidad, precio_unitario, subtotal, created_at, updated_at) KEY(id) VALUES
(1, 1, 1, 1, 49.90, 49.90, '2026-11-05 10:15:00', '2026-11-05 10:15:00'),
(2, 1, 5, 1, 74.90, 74.90, '2026-11-05 10:15:00', '2026-11-05 10:15:00'),
(3, 2, 13, 1, 55.90, 55.90, '2026-11-12 14:40:00', '2026-11-12 14:40:00'),
(4, 2, 15, 1, 72.90, 72.90, '2026-11-12 14:40:00', '2026-11-12 14:40:00'),
(5, 2, 18, 1, 24.10, 24.10, '2026-11-12 14:40:00', '2026-11-12 14:40:00'),
(6, 3, 9, 1, 58.00, 58.00, '2026-11-18 17:20:00', '2026-11-18 17:20:00'),
(7, 3, 10, 1, 60.00, 60.00, '2026-11-18 17:20:00', '2026-11-18 17:20:00'),
(8, 4, 8, 1, 95.00, 95.00, '2026-11-22 11:05:00', '2026-11-22 11:05:00'),
(9, 4, 16, 1, 70.90, 70.90, '2026-11-22 11:05:00', '2026-11-22 11:05:00'),
(10, 5, 17, 1, 34.90, 34.90, '2026-11-25 16:30:00', '2026-11-25 16:30:00'),
(11, 5, 3, 1, 59.90, 59.90, '2026-11-25 16:30:00', '2026-11-25 16:30:00');

ALTER TABLE categoria ALTER COLUMN id RESTART WITH 6;
ALTER TABLE metodo_pago ALTER COLUMN id RESTART WITH 2;
ALTER TABLE producto ALTER COLUMN id RESTART WITH 33;
ALTER TABLE usuarios ALTER COLUMN id RESTART WITH 8;
ALTER TABLE pedido ALTER COLUMN id RESTART WITH 6;
ALTER TABLE detalle_pedido ALTER COLUMN id RESTART WITH 12;
