terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

provider "aws" {
  region = "us-east-1"
}

resource "aws_iam_policy" "organix_ai_policy" {
  name        = "OrganixAIServicePolicy"
  description = "Least-privilege policy for the Organix AI agent"
  policy      = file("../policies/iam_policy.json")
}

resource "aws_iam_role" "organix_ai_agent_role" {
  name               = "OrganixAIAgentRole"
  assume_role_policy = file("../policies/iam_role.json")
}

resource "aws_iam_role_policy_attachment" "attach_ai_policy" {
  role       = aws_iam_role.organix_ai_agent_role.name
  policy_arn = aws_iam_policy.organix_ai_policy.arn
}
