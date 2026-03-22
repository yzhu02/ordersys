USE master

GO
EXEC sp_addlogin @loginame='ordersys_webuser', @passwd='ordersys_webuser', @defdb='ForeignTrade'

GO
EXEC sp_addsrvrolemember @loginame='ordersys_webuser', @rolename='sysadmin'

GO
USE ForeignTrade

GO
EXEC sp_grantdbaccess @loginame='ordersys_webuser', @name_in_db='ordersys_webuser'

GO
EXEC sp_addrolemember @rolename='db_owner',@membername='ordersys_webuser'