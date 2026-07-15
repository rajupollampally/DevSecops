# Organix AI IAM & Saviynt Showcase

This project demonstrates a secure IAM policy and role design for an AI API agent within the `Organix` organization, with governance using SailPoint Saviynt.

## Purpose

- Create a least-privilege IAM policy for AI applications.
- Define a role for an AI agent or service to access protected resources.
- Show how SailPoint Saviynt can manage entitlement, approvals, and lifecycle for the role.
- Present a polished showcase for HR or leadership.

## Project Structure

- `policies/iam_policy.json` — least-privilege AWS IAM policy for AI agent access
- `policies/iam_role.json` — AWS IAM role trust policy for the AI agent
- `terraform/main.tf` — Infrastructure-as-code example to create the policy and role
- `terraform/pam.tf` — Infrastructure-as-code example for privileged session and vendor access logging
- `docs/architecture.md` — architecture summary and deployment flow
- `docs/saviynt_integration.md` — Saviynt governance and entitlement workflow
- `docs/privileged_access_management.md` — privileged access management and session monitoring design
- `docs/vendor_access_playbook.md` — vendor access process and approved session workflow
- `src/agent_demo.py` — sample AI agent demonstrating secure AWS access patterns
- `src/pam_session_demo.py` — demo script for inspecting privileged session history

## Highlights

- **Least privilege** with resource-scoped IAM policy
- **Role-based access** for AI workloads
- **Identity governance** using SailPoint Saviynt controls
- **DevSecOps showcase** for secure AI API access

## How to use

1. Review `policies/iam_policy.json` and `policies/iam_role.json`.
2. Deploy with Terraform in `terraform/main.tf` or adapt to your cloud provisioning workflow.
3. Use `src/agent_demo.py` as a reference for secure runtime use of AWS credentials.
4. Explain the Saviynt workflow in `docs/saviynt_integration.md` during demos.

---

> This project is intended as a showcase artifact to highlight security, governance, and automation skills for AI-enabled infrastructure.
