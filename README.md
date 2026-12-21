# Order Hub (Mule 4)

Учебный проект на Mule 4. Сделан, чтобы разобраться в платформе на типовой задаче интеграции: приём уведомлений об оплате, передача заказов на склад через Kafka, повторы и обработка сбоев. До этого делал такие интеграции на PHP/Laravel (Битрикс24, платёжные уведомления, RabbitMQ).

## Запуск

1. `docker compose up -d` — Kafka и заглушка склада.
2. Создать топики `payments.confirmed` и `payments.confirmed.dlt`.
3. Открыть `orders-proc` в Anypoint Studio и запустить.
4. Проверка: `curl localhost:8081/health`.

## Заглушка склада

`POST localhost:8083/shipments` с заголовком `Idempotency-Key`: 201 — создано, 409 — дубль, 400 — нет ключа. `FAIL_RATE` в `docker-compose.yml` задаёт долю ответов 503.
