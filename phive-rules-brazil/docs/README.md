Brazilian electronic fiscal documents - upstream sources

Only XML Schemas exist. The business rules ("Regras de Validação") are only published as tables in the
"Manual de Orientação do Contribuinte" (MOC) and the "Notas Técnicas" (NT) and are checked by the tax authority.

The ZIP files in this folder are the unchanged originals. Only the files required by the registered root elements
were extracted to src/main/resources/external/schemas/<format>/<schema package>/

NF-e / NFC-e (model 55 / 65)
  Listing: https://www.nfe.fazenda.gov.br/portal/listaConteudo.aspx?tipoConteudo=BMPFMBoln3w=
  PL_010f_v1.04.zip - "Schemas XML NF-e - Pacote de Liberação nº 010f - NT 2025.002 v.1.50 e NT 2026.007 v.1.00 (Publicado em 31/08/26)"
    https://www.nfe.fazenda.gov.br/portal/exibirArquivo.aspx?conteudo=8ITFuBLltXs=
  PL_010g_v1.03.zip - "Pacote de Liberação nº 010g v.1.03 - NT 2026.006 v.1.00 e NT 2026.008 v.1.00" (Publicado em 26/10/26)
    https://www.nfe.fazenda.gov.br/portal/exibirArquivo.aspx?conteudo=EQhOQMgipXY=
  PL_010h_v1.03.zip - "Pacote de Liberação nº 010h v.1.03 - NT 2026.006 v.1.00, NT 2026.008 v.1.01 e NT 2026.005 v.1.00" (Publicado em 13/11/26)
    https://www.nfe.fazenda.gov.br/portal/exibirArquivo.aspx?conteudo=YhWikFoTxUo=
  PL_010i_v1.02.zip - "Pacote de Liberação nº 010i v.1.02 - NT 2025.002 v.1.60 e NT 2026.011 v.1.00" (Publicado em 07/12/2026)
    https://www.nfe.fazenda.gov.br/portal/exibirArquivo.aspx?conteudo=DPdtd5rxWgs=
  PL_009p_NT2024_003_v1.03.zip - only used for "procNFe_v4.00.xsd" (root element "nfeProc"), which is not part of the 010 packages
    https://www.nfe.fazenda.gov.br/portal/exibirArquivo.aspx?conteudo=sjdK/JDjQs8=
  Note: the portal requires cookies (curl -c/-b cookie jar) and the download links are opaque tokens

CT-e (57), CT-e OS (67), GTV-e (64), CT-e Simplificado
  Listing: https://dfe-portal.svrs.rs.gov.br/Cte/Documentos
  PL_CTe_400_NT2026.002 RTC_1.01_corr_2.zip (21/08/2026)
    https://dfe-portal.svrs.rs.gov.br/CTE/DownloadArquivoEstatico/?sistema=CTE&tipoArquivo=2&nomeArquivo=PL_CTe_400_NT2026.002%20RTC_1.01_corr_2.zip
  PL_CTe_400_NT2026.005 RTC SN_1.00_corr.zip (11/11/2026)
    https://dfe-portal.svrs.rs.gov.br/CTE/DownloadArquivoEstatico/?sistema=CTE&tipoArquivo=2&nomeArquivo=PL_CTe_400_NT2026.005%20RTC%20SN_1.00_corr.zip
  Note: the NT 2026.005 "SN" package is cumulative over "PL_CTe_400_NT2026.004 RTC_1.01_corr.zip" (11/11/2026), which is therefore not stored
  PL_CTe_400_NT2026.005 RTC SN_1.01.zip (02/12/2026)
    https://dfe-portal.svrs.rs.gov.br/CTE/DownloadArquivoEstatico/?sistema=CTE&tipoArquivo=2&nomeArquivo=PL_CTe_400_NT2026.005%20RTC%20SN_1.01.zip
  Note: "SN_1.01" is cumulative over "PL_CTe_400_NT2026.004 RTC_1.02.zip" (02/12/2026), which is therefore not stored

MDF-e (58)
  Listing: https://dfe-portal.svrs.rs.gov.br/Mdfe/Documentos
  PL_MDFe_300b_NT012025_1.04.zip (25/04/2026; inner folder is named "..._1.05")
    https://dfe-portal.svrs.rs.gov.br/MDFE/DownloadArquivoEstatico/?sistema=MDFE&tipoArquivo=2&nomeArquivo=PL_MDFe_300b_NT012025_1.04.zip

NFCom (62)
  Listing: https://dfe-portal.svrs.rs.gov.br/NFCOM/Documentos
  PL_NFCOM_1.00_NT2026.002 RTC_1.01.zip (29/06/2026)
    https://dfe-portal.svrs.rs.gov.br/NFCOM/DownloadArquivoEstatico/?sistema=NFCOM&tipoArquivo=2&nomeArquivo=PL_NFCOM_1.00_NT2026.002%20RTC_1.01.zip
  PL_NFCOM_1.00_NT2026.005 RTC SN 1.00.zip (30/10/2026)
    https://dfe-portal.svrs.rs.gov.br/NFCOM/DownloadArquivoEstatico/?sistema=NFCOM&tipoArquivo=2&nomeArquivo=PL_NFCOM_1.00_NT2026.005%20RTC%20SN%201.00.zip
  Note: the NT 2026.005 "SN" package is cumulative over "PL_NFCOM_1.00_NT2026.004 RTC_1.01.zip" (30/10/2026), which is therefore not stored
  PL_NFCOM_1.00_NT2026.005 RTC SN 1.01.zip (02/12/2026)
    https://dfe-portal.svrs.rs.gov.br/NFCOM/DownloadArquivoEstatico/?sistema=NFCOM&tipoArquivo=2&nomeArquivo=PL_NFCOM_1.00_NT2026.005%20RTC%20SN%201.01.zip
  Note: "SN 1.01" is cumulative over "PL_NFCOM_1.00_NT2026.004 RTC_1.02.zip" (02/12/2026), which is therefore not stored

NF3e (66)
  Listing: https://dfe-portal.svrs.rs.gov.br/NF3E/Documentos
  PL_NF3E_1.00a_NT2026.002 RTC_1.01.zip (29/06/2026)
    https://dfe-portal.svrs.rs.gov.br/NF3E/DownloadArquivoEstatico/?sistema=NF3E&tipoArquivo=2&nomeArquivo=PL_NF3E_1.00a_NT2026.002%20RTC_1.01.zip
  PL_NF3E_1.00a_NT2026.004 RTC_1.01.zip (30/10/2026)
    https://dfe-portal.svrs.rs.gov.br/NF3E/DownloadArquivoEstatico/?sistema=NF3E&tipoArquivo=2&nomeArquivo=PL_NF3E_1.00a_NT2026.004%20RTC_1.01.zip
  PL_NF3E_1.00a_NT2026.004 RTC_1.02.zip (02/12/2026)
    https://dfe-portal.svrs.rs.gov.br/NF3E/DownloadArquivoEstatico/?sistema=NF3E&tipoArquivo=2&nomeArquivo=PL_NF3E_1.00a_NT2026.004%20RTC_1.02.zip

BP-e (63), BP-e TM, BP-e TA
  Listing: https://dfe-portal.svrs.rs.gov.br/BPE/Documentos
  PL_BPe_100b_NT2026.002 RTC_1.01.zip (22/06/2026)
    https://dfe-portal.svrs.rs.gov.br/BPE/DownloadArquivoEstatico/?sistema=BPE&tipoArquivo=2&nomeArquivo=PL_BPe_100b_NT2026.002%20RTC_1.01.zip
  PL_BPe_100b_NT2026.005 RTC SN_1.00_corr.zip (11/11/2026)
    https://dfe-portal.svrs.rs.gov.br/BPE/DownloadArquivoEstatico/?sistema=BPE&tipoArquivo=2&nomeArquivo=PL_BPe_100b_NT2026.005%20RTC%20SN_1.00_corr.zip
  Note: the NT 2026.005 "SN" package is cumulative over "PL_BPe_100b_NT2026.004 RTC 1.01_corr.zip" (11/11/2026), which is therefore not stored
  PL_BPe_100b_NT2026.005 RTC SN_1.01.zip (02/12/2026)
    https://dfe-portal.svrs.rs.gov.br/BPE/DownloadArquivoEstatico/?sistema=BPE&tipoArquivo=2&nomeArquivo=PL_BPe_100b_NT2026.005%20RTC%20SN_1.01.zip
  Note: "SN_1.01" is cumulative over "PL_BPe_100b_NT2026.004 RTC 1.02.zip" (02/12/2026), which is therefore not stored
  Note: there is no official "proc" schema for BP-e TA

NFAg (75)
  Listing: https://dfe-portal.svrs.rs.gov.br/NFAG/Documentos
  PL_NFAg_NT2026.002 RTC_1.01.zip (29/06/2026)
    https://dfe-portal.svrs.rs.gov.br/NFAG/DownloadArquivoEstatico/?sistema=NFAG&tipoArquivo=2&nomeArquivo=PL_NFAg_NT2026.002%20RTC_1.01.zip
  PL_NFAg_NT2026.004 RTC_1.01.zip (30/10/2026)
    https://dfe-portal.svrs.rs.gov.br/NFAG/DownloadArquivoEstatico/?sistema=NFAG&tipoArquivo=2&nomeArquivo=PL_NFAg_NT2026.004%20RTC_1.01.zip
  PL_NFAg_NT2026.004 RTC_1.02.zip (02/12/2026)
    https://dfe-portal.svrs.rs.gov.br/NFAG/DownloadArquivoEstatico/?sistema=NFAG&tipoArquivo=2&nomeArquivo=PL_NFAg_NT2026.004%20RTC_1.02.zip

NFGas (76)
  Listing: https://dfe-portal.svrs.rs.gov.br/NFGAS/Documentos
  PL_NFGas_NT2026.002 RTC_1.01.zip (29/06/2026)
    https://dfe-portal.svrs.rs.gov.br/NFGAS/DownloadArquivoEstatico/?sistema=NFGAS&tipoArquivo=2&nomeArquivo=PL_NFGas_NT2026.002%20RTC_1.01.zip
  PL_NFGas_NT2026.004 RTC_1.01.zip (30/10/2026)
    https://dfe-portal.svrs.rs.gov.br/NFGAS/DownloadArquivoEstatico/?sistema=NFGAS&tipoArquivo=2&nomeArquivo=PL_NFGas_NT2026.004%20RTC_1.01.zip
  PL_NFGas_NT2026.004 RTC_1.02.zip (02/12/2026)
    https://dfe-portal.svrs.rs.gov.br/NFGAS/DownloadArquivoEstatico/?sistema=NFGAS&tipoArquivo=2&nomeArquivo=PL_NFGas_NT2026.004%20RTC_1.02.zip

NFS-e Padrão Nacional
  Listing: https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/producao-restrita
    (see also .../documentacao-tecnica/documentacao-atual and .../documentacao-tecnica/rtc)
  esquemas-nfse-rtc-v1-01-20260727.zip - "NFSe-ESQUEMAS_XSD-PRODREST-v1.01-20260727"
    https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/producao-restrita/esquemas-nfse-rtc-v1-01-20260727.zip
  esquemas_prod_restrita_20261020.zip - Produção Restrita package of 2026-10-20 (NT 009, "Atualizado em 20/10/2026")
    https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/producao-restrita/esquemas_prod_restrita_20261020.zip
  esquemas-xsd-producao-restrita-20261124.zip - Produção Restrita package of 2026-11-24 ("Atualizado em 25/11/2026")
    https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/producao-restrita/esquemas-xsd-producao-restrita-20261124.zip
    Changelog: https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/atualizacoes-e-implantacoes
  esquemas-xsd-producao-restrita-20261208.zip - Produção Restrita package of 2026-12-08, layout 1.02
    https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/producao-restrita/esquemas-xsd-producao-restrita-20261208.zip/@@download/file
  Note: byte-identical to the production package esquemas-xsd-v1.02-20261208.zip, which is therefore not stored
    https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/documentacao-atual/esquemas-xsd-v1.02-20261208.zip
  Note: the production endpoints for layout 1.01 and 1.02 run in parallel, so the layout 1.01 package of 2026-11-24 stays
    active (not deprecated)
  Note: the production package nfse-esquemas_xsd-v1-01-20260209.zip is NOT used, because its pattern for the DPS series
    ("^0{0,4}\d{1,5}$") treats "^" and "$" as literals in XSD and therefore rejects all real documents.

SVRS portals: a non-existing file name returns HTTP 200 with 0 bytes - check the size of the download.
