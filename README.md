# Autonomous Cloud Cost Optimization Agent (ACCO)

[![Clojure](https://img.shields.io/badge/Clojure-1.11-blue.svg)](https://clojure.org)
[![License](https://img.shields.io/badge/License-EPL%202.0-green.svg)](https://opensource.org/licenses/EPL-2.0)
[![Status](https://img.shields.io/badge/Status-Active-brightgreen.svg)]()

> *Cloud waste is bleeding enterprises dry. ACCO stops the bleeding.*

## 🚀 Overview
**ACCO** is an autonomous agent system designed to **eliminate** cloud waste, not just report it. Unlike traditional dashboards that require human intervention, ACCO autonomously detects, analyzes, and rectifies inefficiencies across your cloud infrastructure using a multi-agent architecture.

Built with **Clojure** and **core.async**, it leverages the power of CSP (Communicating Sequential Processes) to handle thousands of resource events concurrently with minimal overhead.

## 🏗 Architecture
The system is composed of four decoupled, autonomous agents:

1.  **👁️ Continuous Monitoring Agent**: Scrapes usage metrics from AWS, Azure, and GCP in real-time.
2.  **🧠 Pattern Recognition Agent**: Uses heuristics to detect "Zombie" resources (0% usage) and "Over-provisioned" instances (<20% usage).
3.  **⚡ Optimization Agent**: Generates actionable plans (e.g., *Rightsize t3.2xlarge -> t3.medium*, *Terminate EBS volume*).
4.  **🛡️ Governance Agent**: The safety net. Validates actions against strict policy rules (e.g., *Auto-approve if savings < $50*), maintains immutable audit logs, and executes approved actions.

## ✨ Key Features
-   **Autonomous Execution**: Finds waste and fixes it. No humans required for low-risk changes.
-   **Multi-Cloud Support**: Abstracted provider layer for AWS, Azure, and GCP.
-   **Live Governance Dashboard**: Real-time visualization of agent actions and audit trails.
-   **Simulation Mode**: "Dry Run" capabilities to safe-test optimization logic before touching production.

## 🛠️ Getting Started

### Prerequisites
-   [Leiningen](https://leiningen.org/) 2.9+
-   Java 11+

### Installation
```bash
git clone https://github.com/YOUR-USERNAME/cloud-cost-agent.git
cd cloud-cost-agent
lein deps
```

### Running the Agent
Start the system in **Simulation Mode** (uses Mock Providers):

```bash
lein run
```

Access the **Live Dashboard** at:
👉 [http://localhost:8080](http://localhost:8080)

### Running Tests
Verify the agent integration pipeline:

```bash
lein test
```

## 🌍 Real-World Deployment
To deploy to production:
1.  Implement the `CloudProvider` protocol using [Amazonica](https://github.com/mccraigmccraig/amazonica) (AWS) or [Google Cloud Java](https://github.com/googleapis/google-cloud-java).
2.  Update `core.clj` to inject the real provider implementations.
3.  Configure Slack/Teams webhooks in the Governance Agent for ChatOps approvals.

*See `deployment_guide.md` (internal artifact) for detailed enterprise rollout strategies.*

## 🤝 Contributing
We welcome contributions! Please see `CONTRIBUTING.md` for details on our code of conduct and the process for submitting pull requests.

## 📄 License
Copyright © 2026 Ugodzilla

Distributed under the Eclipse Public License, the same as Clojure.
