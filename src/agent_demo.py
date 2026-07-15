"""Sample AI agent pattern using scoped AWS access."""

import boto3
import json

# This is a sample reference and should be adapted to your environment.

def main():
    sts = boto3.client("sts")

    response = sts.get_caller_identity()
    print("Current AWS identity:", json.dumps(response, indent=2))

    # In a real deployment, the service would assume the IAM role in its runtime environment.
    # This script demonstrates the pattern and can be used for documentation.

    # Example: call a secure API endpoint using temporary credentials.
    # api_client = boto3.client('apigateway')
    # response = api_client.test_invoke_method(
    #     restApiId='abcdef1234',
    #     resourceId='xyz',
    #     httpMethod='POST'
    # )
    # print(response)

    print("\nUse this demo to explain how the AI workload obtains credentials from the assigned IAM role.")


if __name__ == "__main__":
    main()
