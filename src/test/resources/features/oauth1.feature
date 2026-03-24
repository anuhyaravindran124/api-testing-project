Scenario: Validate OAuth1 authentication
  Given User has consumer key and token
  When User sends request with OAuth1 signature
  Then Response status should be 200