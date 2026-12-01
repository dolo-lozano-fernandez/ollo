# OLLO

**OLLO** (Galician for *eye*) is a real-time supervision platform for small industrial plants, demonstrated on a dairy HTST pasteurizer. It collects sensor readings over MQTT, evaluates alarms (LL, L, H, HH, following ISA-18.2), keeps the full history and shows it all in a responsive web dashboard designed after ISA-101 (colour mainly highlights abnormal states).

Final project of the *Desarrollo de Aplicaciones Multiplataforma* (DAM) vocational degree, 2026.

## Screenshots

The user interface is in Spanish.

### Home

![Home dashboard with live values and process diagram](ollo-capturas/home.png)

### Alarms

![Alarm management](ollo-capturas/alarms.png)

### Trends

![Process trends](ollo-capturas/trends.png)

### Demo scenarios

![Demo scenarios screen](ollo-capturas/demo.png)

### Mobile and tablet

Tested with Chrome device mode.

<p>
  <img src="ollo-capturas/home-mobile.png" alt="Home on mobile" width="250">
  <img src="ollo-capturas/alarms-mobile.png" alt="Alarm cards on mobile" width="250">
  <img src="ollo-capturas/alarm-ack-mobile.png" alt="Alarm acknowledgement on mobile" width="250">
</p>

<img src="ollo-capturas/home-tablet.png" alt="Home on tablet" width="600">

## Features

- Live dashboard with a process diagram.
- Alarm management: raise, clear and acknowledge.
- Trends with sensor and time range selection, and optional limit lines.
- Alarm history with date filter and CSV export.
- Audit log, alarm limit configuration and user management.
- Detection of lost communication with the device.
- Responsive layout: on phones, the alarms, alarm history and audit log tables become cards.

## Architecture

```
Simulator ──MQTT──> Mosquitto ──> Spring Boot API ──> MySQL
                                        │
                                        └──REST/JWT──> Angular web app
```

- **Simulator** (Java): publishes the pasteurizer readings once per second and accepts demo scenarios. It uses MQTT Last Will, so the platform detects when the device goes offline.
- **API** (Java 25, Spring Boot 4): stores readings with their quality (GOOD / BAD), calculates the holding time (RT-101), raises and clears alarms, and records relevant actions in an audit trail.
- **Database** (MySQL 8.4): schema managed with Flyway migrations (V1 to V6). Following least privilege, the application user can only `SELECT`, `INSERT` and `UPDATE`; a separate user runs the migrations.
- **Web app** (Angular, Tailwind CSS, daisyUI, ECharts): the user interface.

## Quick start

Requirements: Docker with Docker Compose, and a Java IDE to run the simulator.

Before the first run, create a `.env` file next to `docker-compose.yml` with your own values for these variables:

```env
MYSQL_ROOT_PASSWORD=<your-value>
DB_PASSWORD=<your-value>
FLYWAY_PASSWORD=<your-value>
ADMIN_PASSWORD=<your-value>
JWT_SECRET=<your-long-random-secret>
```

The `.env` file is ignored by Git. No secrets are stored in the repository.

```bash
git clone https://github.com/dololozanofernandez-cloud/ollo-scada
cd ollo-scada
docker compose up -d --build
```

Run the last command once the `.env` file is in place. This starts four containers: `ollo-mysql`, `ollo-mosquitto`, `ollo-api` and `ollo-web`.

Then start the simulator separately (run its main class from the IDE). It publishes a reading every second.

Open the web app at http://localhost:4200

## Roles

| Role | Can do |
|---|---|
| OPERATOR | View the dashboard, trends and history; acknowledge alarms |
| SUPERVISOR | Everything above, plus change alarm limits and read the audit log |
| ADMIN | Everything above, plus manage users, launch demo scenarios and send manual readings |

## Main API endpoints

All endpoints except login require authentication. Some also require a specific role.

| Endpoint | Purpose |
|---|---|
| `POST /api/auth/login` | Log in and get a JWT (8 h) |
| `GET /api/readings/latest` | Latest value of every sensor, with its alarm state |
| `GET /api/readings?tag=&from=&to=` | Sensor history (max. 8 h range) |
| `GET /api/alarms/pending` | Alarms the operator must see |
| `POST /api/alarms/{id}/acknowledge` | Acknowledge an alarm, with an optional comment |
| `GET /api/alarms?from=&to=` | Alarm history |
| `PUT /api/sensors/{id}/limits` | Change alarm limits |
| `GET /api/events` | Audit log |
| `POST /api/users` · `PATCH /api/users/{username}/deactivate` | User management |
| `POST /api/demo/scenario/{scenario}` | Launch a demo scenario in the simulator |
| `GET /api/device/status` | Whether the device is online |

## Demo scenarios

From the **Demo** screen (ADMIN), the simulator can reproduce process faults: temperature drop, high flow, high pressure, faulty sensor (−127, stored as BAD and never raising alarms) and loss of communication.

## Tests

```bash
cd api
mvnw test
```

Unit tests (JUnit and Mockito) cover reading quality, holding-time calculation, alarm zones (including boundary values) and limit validation.

## Author

Developed by Dolores Lozano Fernández — final project of the DAM degree, 2026.

[LinkedIn](https://www.linkedin.com/in/dolores-lozano-fern%C3%A1ndez-b6a6a039b/)