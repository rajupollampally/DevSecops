# Vendor Access Playbook

This playbook describes a controlled process for granting vendor access to Organix sensitive systems.

## Objectives

- Give vendors only the minimum access required.
- Track every access request and session.
- Revoke access immediately when work is complete.
- Make vendor sessions reviewable by security.

## Roles and responsibilities

- **Vendor**: requests access, uses the approved session, and follows supervision rules.
- **IT Operations**: validates the request, provisions the temporary session, and ensures the infrastructure is ready.
- **Security**: approves the vendor entitlement and reviews session artifacts.
- **Business owner**: confirms the business need and scope for vendor access.

## Vendor access workflow

1. **Request**
   - Vendor submits a request through Saviynt or the enterprise access portal.
   - Request includes the target server(s), purpose, start time, and duration.

2. **Review**
   - Security and business owners evaluate the need.
   - If approved, the request becomes a time-bound entitlement.

3. **Provisioning**
   - Create a temporary vendor account or session entitlement.
   - Attach the account to a PAM broker or bastion session.
   - Require MFA and strong authentication.

4. **Supervision**
   - Prefer on-premise or onsite vendor sessions with an escort.
   - If remote, use a monitored connection through a secure jump host.

5. **Session recording**
   - Record the vendor session via the broker or host.
   - Capture video/terminal replay and command audit.
   - Attach the session record to the access ticket.

6. **Wrap-up**
   - Close the session, revoke the temporary entitlement, and confirm the task is complete.
   - Store logs and recordings for audit.

7. **Review**
   - Security reviews the session artifacts.
   - If suspicious activity is found, escalate to incident response.

## Example policies

- Temporary access lasts only for the requested window.
- No persistent privileged account is issued to the vendor.
- All activity is captured and reviewed before approval is considered complete.
- Vendors must use only approved clients and approved network paths.

## Supporting controls

- **Asset inventory**: know which servers contain sensitive data.
- **Network segmentation**: restrict vendor access to a dedicated segment.
- **Logging**: centralize SSH, RDP, SSM, and PAM broker audit logs.
- **Alerting**: detect unusual access patterns or off-hours activity.
- **Retention**: preserve session evidence according to legal and compliance rules.

## Human-centric value

- Proves that access is controlled by people, not by automation alone.
- Demonstrates a repeatable process for third-party access requests.
- Aligns with compliance and HR expectations for vendor risk management.
