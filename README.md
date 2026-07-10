# 🚀 Multithreaded TCP Server with Concurrent Client Handling

A high-performance multithreaded TCP server built in **Java** using the **Java Socket API**. The server leverages a fixed-size thread pool to handle multiple client connections concurrently, improving scalability and reducing request latency compared to a traditional single-threaded server.

## ✨ Features

- ✅ Handles **100+ concurrent client connections**
- ✅ Uses **Java Socket API** for TCP communication
- ✅ Fixed-size **Thread Pool** (`ExecutorService`) for efficient concurrency
- ✅ Thread-per-request architecture
- ✅ Proper resource management using **try-with-resources**
- ✅ Graceful socket and stream cleanup
- ✅ Configurable connection timeout
- ✅ Lightweight and easy to extend

---

## 🛠️ Tech Stack

- Java
- Java Socket API
- TCP/IP
- Multithreading
- ExecutorService (Thread Pool)
- I/O Streams

---

## 📂 Project Structure

```
src/
│
├── Server.java          # Main TCP server
├── Client.java          # Sample client
└── ...
```

---

## ⚙️ How It Works

1. The server starts and listens 
2. Whenever a client connects:
   - The server accepts the connection.
   - A worker thread from the thread pool is assigned.
3. The worker processes the client's request independently.
4. Multiple clients are handled simultaneously without blocking the main server thread.
5. Resources are automatically released after request completion.

---

## 🧵 Thread Pool Architecture

```
                +-------------------+
                |   ServerSocket    |
                +---------+---------+
                          |
                  Accept Connection
                          |
                          ▼
                 +------------------+
                 |  Thread Pool     |
                 | ExecutorService  |
                 +------------------+
                  |    |    |    |
                  ▼    ▼    ▼    ▼
             Worker Worker Worker Worker
                  |    |    |    |
             Client Client Client Client
```

---


## 📈 Performance

| Server Type | Concurrent Clients | Throughput |
|-------------|-------------------|------------|
| Single Thread | 1 | Baseline |
| Multithreaded | 100+ | Significantly Higher |

> The exact throughput improvement depends on hardware, workload, JVM settings, and operating system scheduling.

---

## 📚 Concepts Demonst

- TCP/IP Networking
- Java Sockets
- Client-Server Architecture
- Thread Pools
- Concurrent Programming
- Resource Management
- Blocking I/O
- Exception Handling
- Functional Interfaces (`Consumer<Socket>`)




