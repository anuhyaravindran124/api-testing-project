Scenario: Validate Digest authentication
  Given User has valid credentials
  When User sends request with digest auth
  Then Response should be 200
  
  //in headers
  //Authorization: Digest username="...", realm="...", nonce="..."