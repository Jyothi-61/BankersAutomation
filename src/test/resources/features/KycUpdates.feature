Feature:
#  Scenario:Kyc Pending are there to Approve
#    Given banker is on banker login page
#    When banker enters username "banker5" and password "banker5" and click login
#    Then banker redirect to banker portal
#    Then displays customer kyc pendings
#    When banker "approve" the customer profile name "user66" email "zxcvb@gmail.com"
#    Then check approved declined customer profile is present or not name "user66" email "zxcvb@gmail.com"
#
#  Scenario:Kyc Pending are there to Reject
#    Given banker is on banker login page
#    When banker enters username "banker5" and password "banker5" and click login
#    Then banker redirect to banker portal
#    Then displays customer kyc pendings
#    When banker "reject" the customer profile name "user55" email "user55@gmail.com"
#    Then check approved declined customer profile is present or not name "user55" email "user55@gmail.com"

  @IfNoKyc
  Scenario Outline: No Kyc Pending
    Given banker is on banker login page
    When banker enters username <username> and password <password> and click login
    Then banker redirect to banker portal
    Then displays customer kyc pendings
    Examples:
      | username  | password |
      | "banker5" | "banker5" |

