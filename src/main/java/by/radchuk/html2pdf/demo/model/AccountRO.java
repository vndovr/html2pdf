package by.radchuk.html2pdf.demo.model;

import lombok.Data;

@Data
public class AccountRO {
  private String accountName = "DEMO COMPANY LTD";

  private String branchName = "MAIN BRANCH";

  private String accountNumber = "000000000001234567890";

  private String branchNumber = "000001";

  private String statementDate = "20200402";

  private String statementNumber = "000";

}
