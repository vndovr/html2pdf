package by.radchuk.html2pdf.demo.model;

import java.util.List;

import lombok.Data;

@Data
public class DataRO {

  private AccountRO account;

  private List<MovementRO> movements;
}
