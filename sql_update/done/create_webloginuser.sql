USE ForeignTrade

--EXEC sp_revokedbaccess @name_in_db='ordersys_suppuser'
--GO
--EXEC sp_droplogin @loginame='ordersys_suppuser'
--GO
--EXEC sp_droprole 'supplier'

EXEC sp_addlogin @loginame='ordersys_suppuser', @passwd='ordersys_suppuser', @defdb='ForeignTrade'
GO
EXEC sp_grantdbaccess @loginame='ordersys_suppuser', @name_in_db='ordersys_suppuser'
GO
EXEC sp_addrole 'supplier'
GO
EXEC sp_addrolemember 'supplier', 'ordersys_suppuser'
GO

GRANT SELECT ON suppliers TO supplier
GRANT SELECT ON purchase_orders TO supplier
GRANT SELECT ON purchase_order_detail TO supplier
GRANT SELECT ON storehouse_entry TO supplier
GRANT SELECT ON products TO supplier
GRANT SELECT ON product_detail TO supplier
GRANT SELECT ON bom TO supplier
GRANT SELECT ON shift_transport TO supplier
GRANT SELECT ON shift_transport_detail TO supplier
GRANT SELECT ON purchase_order_unfinished_update TO supplier
GRANT INSERT ON purchase_order_unfinished_update TO supplier
GRANT DELETE ON purchase_order_unfinished_update TO supplier
GRANT UPDATE ON purchase_order_unfinished_update TO supplier
GRANT SELECT ON update_info TO supplier