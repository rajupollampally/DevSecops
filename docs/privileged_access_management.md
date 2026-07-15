# Privileged Access Management (PAM) and Session Monitoring

This document describes a human-centered privileged access design for Organix. It is built around temporary vendor access, just-in-time privilege, and full session auditing for sensitive servers.

## Problem statement

- The organization manages 100+ sensitive servers.
- Vendor or third-party personnel may need temporary access for maintenance or audits.
- Every session must be captured, audited, and approved to prevent data loss and insider risk.

## Core requirements

- Temporary, time-bound access for vendors.
- Strong authorization before access is granted.
- Session recording and command auditing on every privileged login.
- Centralized review and retention of session evidence.

## Solution overview

### 1. Access provisioning

- Use a Privileged Access Management (PAM) tool such as CyberArk, BeyondTrust, or SailPoint Saviynt with a PAM connector.
- Define a temporary vendor entitlement that is:
  - time-limited
  - role-scoped
  - request/approval-based
  - approved by security and operational owners

### 2. Execution environment

- Route vendor logins through a controlled bastion or jump host.
- Prefer a managed session broker such as AWS Systems Manager Session Manager, Azure Bastion, or a commercial PAM broker.
- Avoid direct server login whenever possible.

### 3. Session capture and audit

- Record session activity at the host level and broker level.
- Capture:
  - terminal command history
  - keystrokes (for privileged session auditing only)
  - screen/video recordings for interactive sessions
  - file transfer events
  - session start/stop metadata

### 4. Human review and escalation

- Store session recordings in an encrypted evidence repository.
- Create alerting rules for risky behavior, such as:
  - unauthorized access to sensitive directories
  - attempts to elevate privileges
  - session replay of unusual commands
- Assign a security reviewer to validate every recorded vendor session.

## Example design pattern

1. Vendor requests access through Saviynt.
2. Security approves a temporary privileged account or jump-host session.
3. The vendor uses the broker to connect to the target server.
4. The broker records the session and forwards logs to a secure audit store.
5. After the session ends, the temporary entitlement expires and access is revoked.
6. A human reviewer reviews the session recording and signs off.

## Monitoring and detection

Use one or more of these capabilities:

- **Session recording**: video or terminal replay of live session activity.
- **Command tracing**: audit each executed command by user and process.
- **Keystroke auditing**: capture typed input in privileged sessions for forensic review.
- **Endpoint detection**: collect OS-level process creation and file access events.
- **Session metadata**: record the identity, source IP, device, start time, end time, and approval ticket.

## Privacy and governance

- This capability must be documented in policy and disclosed to all users.
- Use session capture only for privileged work and vendor access scenarios.
- Retain audit artifacts according to company policy and compliance requirements.
- Ensure reviewers are trained and that captured data is protected.

## Why this impresses HR

- Demonstrates a mature security program with human-reviewed governance.
- Shows that vendor access is not just granted, but controlled, recorded, and audited.
- Highlights a strong separation between normal operations and privileged support sessions.
