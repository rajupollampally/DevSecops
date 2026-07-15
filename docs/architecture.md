# Architecture Overview

This showcase presents a secure AI workload architecture for Organix.

## Components

1. **AI Agent / API Service**
   - Runs in a trusted environment such as AWS Lambda, ECS, or EC2.
   - Uses an IAM role to obtain scoped permissions.

2. **AWS IAM Role**
   - Contains the trust policy that allows the service principal to assume the role.
   - Is attached to a least-privilege policy that exposes only required actions.

3. **AWS IAM Policy**
   - Restricts actions to AI API support functions.
   - Limits resource access to only the necessary secrets, logs, and data stores.

4. **SailPoint Saviynt**
   - Governs the role and policy as an entitlement.
   - Provides certification, access request, and attestation controls.

## Data flow

1. The AI service starts with its execution role.
2. The service assumes the `Organix AI Agent Role`.
3. The role grants scoped permissions for API access, secrets retrieval, and logging.
4. Saviynt tracks the role, audits access, and enforces lifecycle policies.

## Security benefits

- Clear separation between identity and workload permissions.
- Centralized governance through Saviynt ensures the role is certified and approved.
- Policy is written for least privilege and can be reviewed by security teams.
