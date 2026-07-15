# SailPoint Saviynt Integration

This document explains how SailPoint Saviynt can be used to govern the Organix AI role and policy.

## Goals

- Ensure the AI role is provisioned only after approval.
- Automate role certification and entitlement reviews.
- Enforce separation of duties between developers and operations.

## Recommended Saviynt workflow

1. **Role onboarding**
   - Create an entitlement in Saviynt representing the AWS IAM role.
   - Import `policies/iam_policy.json` and `policies/iam_role.json` as attachments or documentation.

2. **Access request**
   - Users request access to the AI service role through Saviynt.
   - Approval workflows route requests to security and AI product owners.

3. **Certification & attestation**
   - Quarterly certification campaigns ensure the role is still needed.
   - Managers attest that the AI role remains aligned with business purpose.

4. **Lifecycle management**
   - Saviynt can revoke access when a project ends or when a user changes responsibilities.
   - Use Saviynt connectors to reconcile AWS IAM state with governance records.

## What to highlight for HR

- Saviynt brings visibility into who can access AI systems and why.
- It helps prevent privilege creep by making role assignments reviewable.
- The combination of AWS IAM and Saviynt shows mature identity governance.
