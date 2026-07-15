"""Demonstration script for privileged session audit reporting."""

import boto3
from datetime import datetime, timedelta


def list_recent_sessions(hours=24):
    ssm = boto3.client("ssm")

    cutoff = datetime.utcnow() - timedelta(hours=hours)
    sessions = ssm.describe_sessions(
        State="History",
        Filters=[
            {
                "key": "StartDate",
                "value": cutoff.isoformat()
            }
        ]
    )
    return sessions.get("Sessions", [])


def print_session_summary(sessions):
    if not sessions:
        print("No recent privileged sessions found.")
        return

    print(f"Found {len(sessions)} privileged sessions:\n")
    for session in sessions:
        print("SessionId:", session.get("SessionId"))
        print("  Target:", session.get("Target"))
        print("  Status:", session.get("Status"))
        print("  StartDate:", session.get("StartDate"))
        print("  EndDate:", session.get("EndDate"))
        print("  DocumentName:", session.get("DocumentName"))
        print()


def main():
    sessions = list_recent_sessions()
    print_session_summary(sessions)

    print("\nUse this demo to show how a security team can inspect privileged session history and correlate it with recorded evidence.")


if __name__ == "__main__":
    main()
