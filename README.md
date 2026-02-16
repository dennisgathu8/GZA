# Autonomous Cloud Cost Optimization Agent (ACCO)

[![Clojure](https://img.shields.io/badge/Clojure-1.11-blue.svg)](https://clojure.org)
[![License](https://img.shields.io/badge/License-EPL%202.0-green.svg)](https://opensource.org/licenses/EPL-2.0)

## 🛑 Stop Monitoring. Start Optimizing.

**ACCO** represents a paradigm shift in Cloud FinOps.

For the last decade, the industry has tackled cloud waste with "Visibility Dashboards"—passive tools that require humans to log in, analyze graphs, and manually click buttons. This approach doesn't scale.

**ACCO is an autonomous agent system that proactively eliminates waste.** It treats infrastructure optimization as a continuous control loop, not a monthly report.

---

## 🏗 Architectural Philosophy

We built ACCO on **Clojure** because cloud infrastructure is fundamentally data.

*   **Immutable Infrastructure treated with Immutable Data**: We model cloud resources as immutable maps. Optimization is simply a transformation of that data.
*   **Communicating Sequential Processes (CSP)**: Using `core.async`, we decouple the *detection* of waste from the *execution* of remedies. This allows for massive concurrency—monitoring thousands of resources while maintaining a single, ordered audit trail.
*   **Policy-as-Code Governance**: Safety is not an afterthought. The Governance Agent enforces strict logic boundaries (e.g., *"Never terminate an RDS instance with the prod tag"*) before any API call is made.

## 🧩 The Agentic Workflow

The system operates as a directed acyclic graph (DAG) of four specialized agents:

1.  **👁️ Monitoring Agent (The "Eyes")**
    *   **Role**: Abstraction layer over AWS/Azure/GCP SDKs.
    *   **Behavior**: Polling-based ingress that normalizes provider-specific metrics into a unified domain schema.

2.  **🧠 Pattern Recognition Agent (The "Brain")**
    *   **Role**: heuristic analysis engine.
    *   **Capabilities**:
        *   *Zombie Detection*: Identifies unattached EBS volumes and load balancers with zero requests.
        *   *Rightsizing*: Calculates ideal instance types based on P95 CPU/Memory utilization.

3.  **⚡ Optimization Agent (The "Hands")**
    *   **Role**: Action generator.
    *   **Logic**: Maps problems to specific remedial commands (e.g., `ec2:TerminateInstances`, `autoscaling:SetDesiredCapacity`). It calculates the properties of the action: *Risk Level* and *Estimated Savings*.

4.  **🛡️ Governance Agent (The "Conscience")**
    *   **Role**: Final authorization and audit.
    *   **Protocol**:
        *   **Low Risk**: Autonomous execution (Immediate).
        *   **High Risk**: Blocks execution and requests approvals (ChatOps integration ready).
    *   **Audit**: Writes an immutable ledger of every decision made.

## 🚀 Getting Started

### Prerequisites
*   [Leiningen](https://leiningen.org/) (The build tool of choice)
*   Java JDK 11+

### Simulation Mode (Default)
The agent ships in **Simulation Mode**. It uses `MockProvider` to inject synthetic infrastructure events, allowing you to witness the agent's decision-making process without needing AWS credentials.

1.  **Clone & Run**:
    ```bash
    git clone https://github.com/dennisgathu8/GZA.git
    cd GZA
    lein run
    ```
2.  **Observe the Dashboard**:
    Open `http://localhost:8080`. You will see a real-time feed of the agent autonomously identifying "Over-provisioned" resources and issuing "Rightsizing" commands.

### Production Deployment
To take this to production:

1.  **Swap the Provider**: Implement the `CloudProvider` protocol using [Amazonica](https://github.com/mccraigmccraig/amazonica) (AWS) or [Cognitect AWS API](https://github.com/cognitect-labs/aws-api).
2.  **Define Your Policy**: Edit `cloud-agent.governance/authorize-action?` to reflect your organization's risk tolerance.

## 🧪 Testing Strategy
We rely on **Generative Testing** and Integration tests to ensure correctness.

```bash
lein test
```
Runs the full agent pipeline, asserting that a `MockResource` entering the system results in a correct `AuditLog` entry exiting it.

## 📄 License
Copyright © 2026 Ugodzilla.
Distributed under the Eclipse Public License 2.0.
