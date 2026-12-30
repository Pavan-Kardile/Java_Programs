# System Design Interview Notes

## Recommended Answer Framework

1. Clarify functional and non-functional requirements.
2. Estimate traffic, storage, and peak load.
3. Define APIs or event flows.
4. Draw the high-level architecture.
5. Identify databases and data partitioning.
6. Discuss caching, queues, replication, and fault tolerance.
7. Address consistency, security, monitoring, and failure scenarios.
8. Identify bottlenecks and scale each component.

## URL Shortener

- Generate a unique short code and persist the code-to-URL mapping.
- Use Base62 for compact IDs.
- Store hot mappings in Redis and cold mappings in a database.
- Use read replicas and consistent hashing or database sharding as traffic grows.
- Add expiry, abuse prevention, redirects, and analytics.
- Define availability, latency, and redirect count estimates before choosing a database.

## Distributed Rate Limiter

- Choose a limit policy: fixed window, sliding window, or token bucket.
- Store counters in Redis for low-latency distributed enforcement.
- Use Lua scripts or atomic Redis operations to prevent race conditions.
- Include keying rules such as user ID, API key, IP, or endpoint.
- Return HTTP 429 and `Retry-After` when a request exceeds the limit.
- Fail open or closed depending on product requirements.

## Chat Application

- Use WebSockets or a managed real-time gateway for live delivery.
- Persist conversations and messages in a partitioned database.
- Use an event bus for fan-out and offline notification delivery.
- Partition conversations consistently and maintain read/write indexes.
- Guarantee ordering with per-conversation sequence numbers.
- Encrypt transport and stored messages; support block, report, and moderation workflows.

## Notification System

- Accept notification events through an API or message queue.
- Separate channel workers for email, SMS, and push notifications.
- Deduplicate events with an idempotency key.
- Store delivery state and retries in a durable queue or database.
- Use exponential backoff and dead-letter queues.
- Track delivery, bounce, and read rates.

## File Upload and Storage System

- Issue signed upload URLs so clients upload directly to object storage.
- Store metadata in a database and object keys in a partitioned namespace.
- Generate thumbnails or transcoded objects through asynchronous workers.
- Use checksums and resumeable uploads for large files.
- Apply lifecycle rules, encryption, quotas, and malware scanning.
- Serve downloads through a CDN with signed URLs and cache invalidation.
