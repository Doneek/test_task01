INSERT INTO users (identifier, first_name, last_name, middle_name, pinfl, phone, username, balance, created_at, updated_at)
VALUES
    ('11111111-1111-1111-1111-111111111111', 'Ivan', 'Ivanov', 'Ivanovich', '1234567890', '+998901234567', 'ivan', 1000, now(), now()),
    ('22222222-2222-2222-2222-222222222222', 'Petr', 'Petrov', 'Petrovich', '0987654321', '+998909876543', 'petr', 2000, now(), now());

INSERT INTO transactions (identifier, amount, details, type, user_id, created_at, updated_at)
VALUES
    ('33333333-3333-3333-3333-333333333333', 500, 'Popolnenie scheta', 'CREDIT', '11111111-1111-1111-1111-111111111111', now(), now()),
    ('44444444-4444-4444-4444-444444444444', 300, 'Snyatie nalichnyh', 'DEBIT', '22222222-2222-2222-2222-222222222222', now(), now());
