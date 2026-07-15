resource "aws_cloudwatch_log_group" "ssm_session_logs" {
  name              = "/organix/ssm/session-manager"
  retention_in_days = 365
}

resource "aws_iam_policy" "organix_pam_policy" {
  name        = "OrganixPAMSessionPolicy"
  description = "Policy for Systems Manager session logging and temporary privileged access"
  policy      = file("../policies/pam_iam_policy.json")
}

resource "aws_iam_role" "organix_ssm_session_role" {
  name = "OrganixSSMSessionRole"

  assume_role_policy = jsonencode({
    Version = "2012-10-17"
    Statement = [
      {
        Effect = "Allow"
        Principal = {
          Service = "ec2.amazonaws.com"
        }
        Action = "sts:AssumeRole"
      }
    ]
  })
}

resource "aws_iam_role_policy_attachment" "attach_pam_policy" {
  role       = aws_iam_role.organix_ssm_session_role.name
  policy_arn = aws_iam_policy.organix_pam_policy.arn
}
