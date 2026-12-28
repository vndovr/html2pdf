# html2pdf: PDF reports from HTML templates

An example Quarkus REST service that generates PDF reports in Java without JasperReports. You design the report as an
HTML page with CSS, [Handlebars](https://github.com/jknack/handlebars.java) fills it with data, and a library converts
the result to PDF.

Two converters are included:

| Library | PDF engine | Method in `Html2PdfConvertor` |
| --- | --- | --- |
| [Flying Saucer](https://github.com/flyingsaucerproject/flyingsaucer) | iText | `toPdfWithIText`, used by the demo |
| [Open HTML to PDF](https://github.com/danfickle/openhtmltopdf) | PDFBox | `toPdfWithPdfBox` |

To switch, change the call in
[`TemplateImpl`](src/main/java/by/radchuk/html2pdf/internal/TemplateImpl.java).

## Run the demo

You need JDK 11 and Maven.

```sh
mvn quarkus:dev
```

Open http://localhost:8080/api/print. The browser shows a sample bank statement with fictional data.

## Make your own report

1. Put an HTML template in `src/main/resources/templates`. The demo uses
   [`index.html`](src/main/resources/templates/index.html).
2. Inject it by file name and pass it your data:

   ```java
   @Inject
   @Name("index.html")
   Template template;

   byte[] pdf = template.generate(data);
   ```

[`Resource`](src/main/java/by/radchuk/html2pdf/demo/Resource.java) shows the whole REST endpoint.

## Designing HTML for print

- [Designing for print with CSS](https://www.smashingmagazine.com/2015/01/designing-for-print-with-css/), a good overview
- [CSS Paged Media](https://www.w3.org/TR/css-page-3/), specification
- [CSS Generated Content for Paged Media](https://www.w3.org/TR/css-gcpm-3/), specification

## License

[GNU Lesser General Public License v3.0](LICENSE)
